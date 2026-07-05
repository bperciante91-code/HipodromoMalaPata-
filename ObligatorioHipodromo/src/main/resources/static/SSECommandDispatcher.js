/**
 * SSECommandDispatcher - Gestor de conexiones Server-Sent Events
 * Conecta automáticamente al instanciar y delega mensajes al CommandDispatcher
 */
class SSECommandDispatcher {

  constructor(url, commandDispatcher, onConnectionClosed) {
    if (!commandDispatcher) {
      throw new Error('Invalid CommandDispatcher: commandDispatcher parameter is required');
    }
    if (typeof commandDispatcher.processCommands !== 'function') {
      throw new Error('Invalid CommandDispatcher: missing processCommands() method. Make sure you pass a valid CommandDispatcher instance.');
    }

    this.url = url;
    this.commandDispatcher = commandDispatcher;
    this.onConnectionClosed = onConnectionClosed;
    this.eventSource = null;

    this._connect();
  }

  _connect() {
    try {
      this.eventSource = new EventSource(this.url, { withCredentials: true });

      this.eventSource.onmessage = (event) => {
        try {
          const json = JSON.parse(event.data);
          this.commandDispatcher.processCommands(json);
        } catch (e) {
          console.error('SSE: Error al parsear mensaje:', event.data, e);
        }
      };

      this.eventSource.onerror = (event) => {
        console.warn('SSE: Conexión cerrada por el servidor');
        this.disconnect();
        if (this.onConnectionClosed && typeof this.onConnectionClosed === 'function') {
          try {
            this.onConnectionClosed(event);
          } catch (e) {
            console.error('SSE: Error en callback onConnectionClosed:', e);
          }
        }
      };

      this.eventSource.onopen = () => {
        console.log(`SSE: Conectado exitosamente a ${this.url}`);
      };

    } catch (error) {
      console.error('SSE: Error al crear conexión:', error);
      throw error;
    }
  }

  disconnect() {
    if (this.eventSource) {
      this.eventSource.close();
      this.eventSource = null;
      console.log('SSE: Conexión cerrada');
    }
  }

  isConnected() {
    return this.eventSource !== null && this.eventSource.readyState === EventSource.OPEN;
  }
}

export default SSECommandDispatcher;
export { SSECommandDispatcher };

if (typeof window !== 'undefined') {
  window.SSECommandDispatcher = SSECommandDispatcher;
}
if (typeof globalThis !== 'undefined') {
  globalThis.SSECommandDispatcher = SSECommandDispatcher;
}