import { CartItem } from './types';

type Listener<T = any> = (data: T) => void;

class EventBus {
  private listeners: Record<string, Listener[]> = {};

  on(event: string, listener: Listener) {
    if (!this.listeners[event]) this.listeners[event] = [];
    this.listeners[event].push(listener);
  }

  emit(event: string, data?: any) {
    if (this.listeners[event]) {
      this.listeners[event].forEach(listener => listener(data));
    }
  }

  off(event: string, listener: Listener) {
    if (this.listeners[event]) {
      this.listeners[event] = this.listeners[event].filter(l => l !== listener);
    }
  }
}

export const eventBus = new EventBus();
export const CART_ADD = 'CART_ADD';
export const CART_UPDATE = 'CART_UPDATE';