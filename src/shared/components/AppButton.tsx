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
