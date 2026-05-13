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