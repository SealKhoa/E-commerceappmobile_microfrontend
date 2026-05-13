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