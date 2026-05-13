import { create } from 'zustand';
import { CartItem } from '../../shared/types';
import { eventBus, CART_ADD } from '../../shared/eventBus';

interface CartState {
  items: CartItem[];
  addItem: (item: CartItem) => void;
  updateQuantity: (id: string, quantity: number) => void;
}

export const useCartStore = create<CartState>((set) => ({
  items: [],
  addItem: (item) => {
    set((state) => {
      const exists = state.items.find((i) => i.id === item.id);
      const newItems = exists
        ? state.items.map((i) =>
            i.id === item.id ? { ...i, quantity: i.quantity + item.quantity } : i
          )
        : [...state.items, item];
      return { items: newItems };
    });
  },
  updateQuantity: (id, quantity) => {
    set((state) => ({
      items:
        quantity > 0
          ? state.items.map((i) =>
              i.id === id ? { ...i, quantity } : i
            )
          : state.items.filter((i) => i.id !== id),
    }));
  },
}));

// Subscribe to eventBus
eventBus.on(CART_ADD, (item: CartItem) => useCartStore.getState().addItem(item));