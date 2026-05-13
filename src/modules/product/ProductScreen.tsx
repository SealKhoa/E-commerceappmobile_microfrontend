import React, { useState } from 'react';
import { FlatList, View, Text, StyleSheet, TouchableOpacity } from 'react-native';
import { useNavigation, NavigationProp } from '@react-navigation/native';
import ProductCard from '../../shared/components/ProductCard';
import AppButton from '../../shared/components/AppButton';
import SideMenu from '../../shared/components/SideMenu';
import { products } from './products.mock';
import { useCartStore } from '../cart/cartStore';
import { theme } from '../../shared/theme';

const ProductScreen = () => {
  const navigation = useNavigation<NavigationProp<Record<string, object | undefined>>>();
  const items = useCartStore((state) => state.items);
  const cartCount = items.reduce((sum, item) => sum + item.quantity, 0);
  const [menuVisible, setMenuVisible] = useState(false);

  const menuOptions = [
    {
      id: 'contact',
      label: '📞 Liên Hệ',
      onPress: () => {
        // Navigate to contact or show contact info
        alert('Liên Hệ: 0987654321 | Email: support@example.com');
      },
    },
    {
      id: 'promotion',
      label: '🎉 Khuyến Mãi',
      onPress: () => {
        alert('🎉 Khuyến Mãi Đặc Biệt:\n\n• Giảm 20% cho mua từ 3 sản phẩm\n• Miễn phí vận chuyển cho đơn > $500');
      },
    },
    {
      id: 'profile',
      label: '👤 Hồ Sơ',
      onPress: () => {
        navigation.navigate('Profile');
      },
    },
  ];

  return (
    <View style={styles.container}>
      <View style={styles.headerRow}>
        <TouchableOpacity style={styles.menuButton} onPress={() => setMenuVisible(true)}>
          <Text style={styles.menuIcon}>☰</Text>
        </TouchableOpacity>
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
      <SideMenu visible={menuVisible} onClose={() => setMenuVisible(false)} options={menuOptions} />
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
    gap: theme.spacing.sm,
  },
  menuButton: {
    padding: theme.spacing.sm,
    justifyContent: 'center',
    alignItems: 'center',
    minWidth: 44,
    minHeight: 44,
  },
  menuIcon: {
    fontSize: 24,
    color: theme.colors.primary,
  },
  title: {
    fontSize: 20,
    fontWeight: '800',
    color: theme.colors.text,
    flex: 1,
    textAlign: 'center',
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