# 📱 MicroFrontend Mobile - Tổng Hợp Mã Nguồn

**Tên Dự Án:** MicroFrontendMobile  
**Phiên Bản:** 1.0.0  
**Công Nghệ:** React Native + Expo  
**Ngôn Ngữ:** TypeScript  

---

## 📋 Cấu Trúc Dự Án

```
MicrofrontendMobile/
├── App.tsx                 # Root component
├── index.ts               # Entry point
├── app.json              # Expo configuration
├── package.json          # Dependencies
├── tsconfig.json         # TypeScript config
├── src/
│   ├── App.tsx           # Backup app component
│   ├── container/
│   │   └── AppNavigator.tsx      # Navigation setup
│   ├── modules/
│   │   ├── product/
│   │   │   ├── ProductScreen.tsx
│   │   │   └── products.mock.ts
│   │   ├── cart/
│   │   │   ├── CartScreen.tsx
│   │   │   └── cartStore.ts
│   │   └── profile/
│   │       ├── ProfileScreen.tsx
│   │       └── validation.ts
│   └── shared/
│       ├── theme.ts
│       ├── types.ts
│       ├── eventBus.ts
│       └── components/
│           ├── AppButton.tsx
│           └── ProductCard.tsx
```

---

## 📦 Dependencies

### Runtime
- **expo**: ~54.0.33 - React Native framework for mobile
- **react**: 19.1.0 - UI library
- **react-native**: 0.81.5 - Mobile development
- **@react-navigation/native**: ^6.1.18 - Navigation library
- **@react-navigation/bottom-tabs**: ^6.6.1 - Tab navigation
- **react-native-screens**: ~4.16.0 - Screen optimization
- **react-native-safe-area-context**: ~5.6.0 - Safe area handling
- **react-native-gesture-handler**: ~2.28.0 - Gesture support
- **react-native-reanimated**: ~4.1.1 - Animation library
- **zustand**: ^5.0.13 - State management
- **zod**: ^4.4.3 - Schema validation

### Development
- **typescript**: ~5.9.2
- **@types/react**: ~19.1.0
- **@types/react-native**: ^0.73.0

---

## 🎨 Theme System (src/shared/theme.ts)

```typescript
export const theme = {
  colors: {
    primary: '#2563EB',        // Blue
    secondary: '#10B981',      // Green
    background: '#F8FAFC',     // Light gray
    surface: '#FFFFFF',        // White
    border: '#E2E8F0',        // Border gray
    text: '#111827',          // Dark text
    muted: '#6B7280',         // Muted gray
    danger: '#EF4444',        // Red
    success: '#22C55E',       // Green
  },
  spacing: {
    xs: 8,
    sm: 12,
    md: 16,
    lg: 20,
    xl: 28,
  },
  radius: 16,
};
```

---

## 🔧 Core Files

### 1. Entry Point (index.ts)

```typescript
import { registerRootComponent } from 'expo';
import App from './App';

registerRootComponent(App);
```

### 2. Root Component (App.tsx)

```typescript
import React from 'react';
import { StatusBar } from 'expo-status-bar';
import AppNavigator from './src/container/AppNavigator';

export default function App() {
  return (
    <>
      <StatusBar style="auto" />
      <AppNavigator />
    </>
  );
}
```

### 3. Types (src/shared/types.ts)

```typescript
export interface Product {
  id: string;
  name: string;
  price: number;
  image: string;
}

export interface CartItem extends Product {
  quantity: number;
}

export type ScreenNames = 'Product' | 'Cart' | 'Profile';
```

### 4. Event Bus (src/shared/eventBus.ts)

```typescript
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
```

---

## 🧩 Shared Components

### AppButton (src/shared/components/AppButton.tsx)

```typescript
import React from 'react';
import { TouchableOpacity, Text, StyleSheet, ViewStyle, TextStyle } from 'react-native';
import { theme } from '../theme';

type ButtonVariant = 'primary' | 'secondary' | 'danger' | 'ghost';

interface ButtonProps {
  title: string;
  onPress: () => void;
  variant?: ButtonVariant;
  disabled?: boolean;
  style?: ViewStyle | ViewStyle[];
}

const AppButton: React.FC<ButtonProps> = ({ title, onPress, variant = 'primary', disabled = false, style }) => {
  const backgroundColor =
    variant === 'secondary'
      ? theme.colors.secondary
      : variant === 'danger'
      ? theme.colors.danger
      : variant === 'ghost'
      ? 'transparent'
      : theme.colors.primary;

  const textColor = variant === 'ghost' ? theme.colors.primary : theme.colors.surface;

  return (
    <TouchableOpacity
      activeOpacity={0.8}
      onPress={onPress}
      disabled={disabled}
      style={[styles.button, { backgroundColor, opacity: disabled ? 0.55 : 1 }, style]}
    >
      <Text style={[styles.text, { color: textColor }]}>{title}</Text>
    </TouchableOpacity>
  );
};

const styles = StyleSheet.create({
  button: {
    paddingVertical: 12,
    paddingHorizontal: 16,
    borderRadius: theme.radius,
    alignItems: 'center',
    justifyContent: 'center',
    minWidth: 120,
  },
  text: {
    fontSize: 14,
    fontWeight: '700',
  } as TextStyle,
});

export default AppButton;
```

### ProductCard (src/shared/components/ProductCard.tsx)

```typescript
import React from 'react';
import { View, Text, Image, StyleSheet } from 'react-native';
import { Product } from '../types';
import { eventBus, CART_ADD } from '../eventBus';
import AppButton from './AppButton';

interface Props { product: Product; }

const ProductCard: React.FC<Props> = ({ product }) => (
  <View style={styles.card}>
    <Image source={{ uri: product.image }} style={styles.image} />
    <Text style={styles.name}>{product.name}</Text>
    <Text style={styles.price}>${product.price}</Text>
    <AppButton
      title="Thêm vào giỏ"
      onPress={() => eventBus.emit(CART_ADD, { ...product, quantity: 1 })}
      style={styles.button}
    />
  </View>
);

const styles = StyleSheet.create({
  card: {
    width: 160,
    margin: 10,
    padding: 14,
    backgroundColor: '#FFFFFF',
    borderRadius: 20,
    borderWidth: 1,
    borderColor: '#E2E8F0',
    alignItems: 'center',
    shadowColor: '#000',
    shadowOpacity: 0.05,
    shadowRadius: 10,
    elevation: 3,
  },
  image: { width: 120, height: 120, borderRadius: 16, marginBottom: 10 },
  name: { fontSize: 14, color: '#111827', marginBottom: 6, textAlign: 'center' },
  price: { fontSize: 16, fontWeight: '700', color: '#2563EB', marginBottom: 10 },
  button: { width: '100%' },
});

export default ProductCard;
```

---

## 🗂️ Module: Product (src/modules/product/)

### ProductScreen.tsx

```typescript
import React from 'react';
import { FlatList, View, Text, StyleSheet } from 'react-native';
import { useNavigation, NavigationProp } from '@react-navigation/native';
import ProductCard from '../../shared/components/ProductCard';
import AppButton from '../../shared/components/AppButton';
import { products } from './products.mock';
import { useCartStore } from '../cart/cartStore';
import { theme } from '../../shared/theme';

const ProductScreen = () => {
  const navigation = useNavigation<NavigationProp<Record<string, object | undefined>>>();
  const items = useCartStore((state) => state.items);
  const cartCount = items.reduce((sum, item) => sum + item.quantity, 0);

  return (
    <View style={styles.container}>
      <View style={styles.headerRow}>
        <Text style={styles.title}>Sản phẩm</Text>
        {cartCount > 0 && (
          <AppButton
            title={`Giỏ hàng (${cartCount})`}
            onPress={() => navigation.navigate('Cart')}
            variant="secondary"
            style={styles.cartButton}
          />
        )}
      </View>
      <FlatList
        data={products}
        renderItem={({ item }) => <ProductCard product={item} />}
        numColumns={2}
        keyExtractor={(item) => item.id}
        contentContainerStyle={styles.list}
      />
    </View>
  );
};

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: theme.colors.background,
  },
  headerRow: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    padding: theme.spacing.md,
  },
  title: {
    fontSize: 24,
    fontWeight: '800',
    color: theme.colors.text,
  },
  cartButton: {
    minWidth: 130,
  },
  list: {
    paddingHorizontal: theme.spacing.md,
    paddingBottom: theme.spacing.lg,
  },
});

export default ProductScreen;
```

### products.mock.ts

```typescript
import { Product } from '../../shared/types';

export const products: Product[] = [
  { id: '1', name: 'iPhone 15', price: 999, image: 'https://example.com/iphone.jpg' },
  { id: '2', name: 'Samsung S24', price: 899, image: 'https://example.com/samsung.jpg' },
  { id: '3', name: 'MacBook Air', price: 1299, image: 'https://example.com/macbook.jpg' },
];
```

---

## 🛒 Module: Cart (src/modules/cart/)

### CartScreen.tsx

```typescript
import React, { useMemo } from 'react';
import { View, Text, FlatList, StyleSheet, Alert } from 'react-native';
import AppButton from '../../shared/components/AppButton';
import { useCartStore } from './cartStore';
import { CartItem } from '../../shared/types';
import { theme } from '../../shared/theme';

const CartScreen = () => {
  const { items, updateQuantity } = useCartStore();
  const total = useMemo(
    () => items.reduce((sum, item) => sum + item.price * item.quantity, 0),
    [items]
  );

  const handleCreateOrder = () => {
    Alert.alert('Tạo đơn hàng', 'Đơn hàng của bạn đã được tạo thành công!');
  };

  const renderItem = ({ item }: { item: CartItem }) => (
    <View style={styles.itemCard}>
      <View style={styles.itemInfo}>
        <Text style={styles.itemName}>{item.name}</Text>
        <Text style={styles.itemMeta}>Số lượng: {item.quantity}</Text>
        <Text style={styles.itemMeta}>Giá: ${(item.price * item.quantity).toFixed(2)}</Text>
      </View>
      <AppButton title="Xóa" onPress={() => updateQuantity(item.id, 0)} variant="danger" style={styles.removeButton} />
    </View>
  );

  return (
    <View style={styles.container}>
      <Text style={styles.heading}>Giỏ hàng</Text>
      {items.length === 0 ? (
        <View style={styles.emptyState}>
          <Text style={styles.emptyText}>Giỏ hàng của bạn hiện chưa có sản phẩm.</Text>
        </View>
      ) : (
        <FlatList
          data={items}
          renderItem={renderItem}
          keyExtractor={(item) => item.id}
          contentContainerStyle={styles.list}
        />
      )}
      <View style={styles.footer}>
        <View>
          <Text style={styles.totalLabel}>Total</Text>
          <Text style={styles.totalValue}>${total.toFixed(2)}</Text>
        </View>
        <AppButton
          title="Tạo đơn hàng"
          onPress={handleCreateOrder}
          disabled={items.length === 0}
          style={styles.orderButton}
        />
      </View>
    </View>
  );
};

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: theme.colors.background,
    padding: theme.spacing.md,
  },
  heading: {
    fontSize: 24,
    fontWeight: '800',
    color: theme.colors.text,
    marginBottom: theme.spacing.md,
  },
  list: {
    paddingBottom: theme.spacing.lg,
  },
  itemCard: {
    flexDirection: 'row',
    justifyContent: 'space-between',
    alignItems: 'center',
    backgroundColor: theme.colors.surface,
    borderRadius: theme.radius,
    padding: theme.spacing.md,
    marginBottom: theme.spacing.sm,
    borderWidth: 1,
    borderColor: theme.colors.border,
  },
  itemInfo: {
    flex: 1,
    marginRight: theme.spacing.sm,
  },
  itemName: {
    fontSize: 16,
    fontWeight: '700',
    color: theme.colors.text,
    marginBottom: 6,
  },
  itemMeta: {
    color: theme.colors.muted,
    marginBottom: 4,
  },
  removeButton: {
    minWidth: 90,
  },
  footer: {
    marginTop: theme.spacing.md,
    paddingTop: theme.spacing.md,
    borderTopWidth: 1,
    borderTopColor: theme.colors.border,
  },
  totalLabel: {
    color: theme.colors.muted,
    fontSize: 14,
  },
  totalValue: {
    fontSize: 28,
    fontWeight: '800',
    color: theme.colors.text,
  },
  orderButton: {
    marginTop: theme.spacing.md,
  },
  emptyState: {
    flex: 1,
    justifyContent: 'center',
    alignItems: 'center',
    paddingTop: theme.spacing.xl,
  },
  emptyText: {
    color: theme.colors.muted,
    fontSize: 16,
  },
});

export default CartScreen;
```

### cartStore.ts

```typescript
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
```

---

## 👤 Module: Profile (src/modules/profile/)

### ProfileScreen.tsx

```typescript
import React, { useState } from 'react';
import { View, Text, TextInput, Button, Alert } from 'react-native';
import { profileSchema } from './validation';
import { ZodError } from 'zod';

const ProfileScreen = () => {
  const [form, setForm] = useState({ name: '', email: '' });

  const handleSubmit = () => {
    try {
      profileSchema.parse(form);
      Alert.alert('Thành công', 'Cập nhật profile OK');
    } catch (error) {
      if (error instanceof ZodError) {
        Alert.alert('Lỗi', error.issues[0].message);
      } else {
        Alert.alert('Lỗi', 'Lỗi không xác định');
      }
    }
  };

  return (
    <View style={{ flex: 1, padding: 20 }}>
      <TextInput placeholder="Tên" value={form.name} onChangeText={text => setForm({ ...form, name: text })} />
      <TextInput placeholder="Email" value={form.email} onChangeText={text => setForm({ ...form, email: text })} />
      <Button title="Cập nhật" onPress={handleSubmit} />
    </View>
  );
};

export default ProfileScreen;
```

### validation.ts

```typescript
import { z } from 'zod';

export const profileSchema = z.object({
  name: z.string().min(1, 'Tên không được rỗng'),
  email: z.string().email('Email không hợp lệ'),
});
```

---

## 🧭 Navigation (src/container/AppNavigator.tsx)

```typescript
import React from 'react';
import { DefaultTheme, NavigationContainer } from '@react-navigation/native';
import { createBottomTabNavigator } from '@react-navigation/bottom-tabs';
import ProductScreen from '../modules/product/ProductScreen';
import CartScreen from '../modules/cart/CartScreen';
import ProfileScreen from '../modules/profile/ProfileScreen';
import { theme } from '../shared/theme';

const Tab = createBottomTabNavigator();

const navTheme = {
  ...DefaultTheme,
  colors: {
    ...DefaultTheme.colors,
    primary: theme.colors.primary,
    background: theme.colors.background,
    card: theme.colors.surface,
    text: theme.colors.text,
    border: theme.colors.border,
    notification: theme.colors.secondary,
  },
};

const AppNavigator = () => (
  <NavigationContainer theme={navTheme}>
    <Tab.Navigator
      screenOptions={{
        headerStyle: { backgroundColor: theme.colors.primary },
        headerTintColor: theme.colors.surface,
        tabBarActiveTintColor: theme.colors.primary,
        tabBarInactiveTintColor: theme.colors.muted,
        tabBarStyle: { backgroundColor: theme.colors.surface, borderTopColor: theme.colors.border },
      }}
    >
      <Tab.Screen name="Product" component={ProductScreen} />
      <Tab.Screen name="Cart" component={CartScreen} />
      <Tab.Screen name="Profile" component={ProfileScreen} />
    </Tab.Navigator>
  </NavigationContainer>
);

export default AppNavigator;
```

---

## ⚙️ Configuration Files

### app.json

```json
{
  "expo": {
    "name": "MicroFrontendMobile",
    "slug": "MicroFrontendMobile",
    "version": "1.0.0",
    "orientation": "portrait",
    "icon": "./assets/icon.png",
    "userInterfaceStyle": "light",
    "newArchEnabled": true,
    "splash": {
      "image": "./assets/splash-icon.png",
      "resizeMode": "contain",
      "backgroundColor": "#ffffff"
    },
    "ios": {
      "supportsTablet": true
    },
    "android": {
      "adaptiveIcon": {
        "foregroundImage": "./assets/adaptive-icon.png",
        "backgroundColor": "#ffffff"
      },
      "edgeToEdgeEnabled": true,
      "predictiveBackGestureEnabled": false
    },
    "web": {
      "favicon": "./assets/favicon.png"
    }
  }
}
```

### tsconfig.json

```json
{
  "extends": "expo/tsconfig.base",
  "compilerOptions": {
    "target": "ES2022",
    "lib": ["ES2022", "DOM", "DOM.Iterable"],
    "jsx": "react-jsx",
    "module": "ESNext",
    "skipLibCheck": true,
    "esModuleInterop": true,
    "allowSyntheticDefaultImports": true,
    "strict": true,
    "resolveJsonModule": true,
    "declaration": true,
    "declarationMap": true,
    "sourceMap": true,
    "moduleResolution": "bundler"
  },
  "include": ["**/*.ts", "**/*.tsx"],
  "exclude": ["node_modules"]
}
```

---

## 🚀 Chạy Ứng Dụng

### Cài đặt dependencies
```bash
npm install
```

### Chạy trên Expo Go
```bash
npm start
```

### Build cho Android
```bash
npm run android
```

### Build cho iOS
```bash
npm run ios
```

### Build cho Web
```bash
npm run web
```

---

## ✨ Tính Năng Chính

✅ **Quản Lý Sản Phẩm**
- Hiển thị danh sách sản phẩm với mock data
- Thêm sản phẩm vào giỏ hàng

✅ **Quản Lý Giỏ Hàng**
- Thêm/xóa sản phẩm
- Tính tổng giá
- Tạo đơn hàng

✅ **Hồ Sơ Người Dùng**
- Form cập nhật profile
- Validation với Zod

✅ **Design System**
- Theme chung (màu, spacing, radius)
- Component AppButton tái sử dụng
- Giao diện đồng bộ MicroFrontend

✅ **State Management**
- Zustand cho giỏ hàng
- EventBus cho communication

---

## 📝 Công Nghệ Sử Dụng

| Công Nghệ | Phiên Bản | Mục Đích |
|-----------|-----------|---------|
| React Native | 0.81.5 | Mobile development |
| React Navigation | 6.1.18 | Navigation |
| Zustand | 5.0.13 | State management |
| Zod | 4.4.3 | Schema validation |
| TypeScript | 5.9.2 | Type safety |
| Expo | 54.0.33 | Mobile framework |

---

## 📚 Cấu Trúc MicroFrontend

```
Shared Layer (theme, components, types, eventBus)
    ↓
Modules (product, cart, profile)
    ↓
Navigation (AppNavigator)
    ↓
Root (App)
```

---

**Ngày tạo:** 13/05/2026  
**Trạng thái:** ✅ Hoàn thành
