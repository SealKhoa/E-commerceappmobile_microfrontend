import React, { useState } from 'react';
import { View, Text, TextInput, ScrollView, StyleSheet, Alert, Image } from 'react-native';
import AppButton from '../../shared/components/AppButton';
import { profileSchema } from './validation';
import { mockUserProfile, UserProfile } from './profile.mock';
import { ZodError } from 'zod';
import { theme } from '../../shared/theme';

const ProfileScreen = () => {
  const [form, setForm] = useState<UserProfile>(mockUserProfile);
  const [isEditing, setIsEditing] = useState(false);

  const handleSubmit = () => {
    try {
      profileSchema.parse({ name: form.name, email: form.email });
      Alert.alert('Thành công', 'Cập nhật profile thành công!');
      setIsEditing(false);
    } catch (error) {
      if (error instanceof ZodError) {
        Alert.alert('Lỗi', error.issues[0].message);
      } else {
        Alert.alert('Lỗi', 'Lỗi không xác định');
      }
    }
  };

  return (
    <ScrollView style={styles.container}>
      <View style={styles.content}>
        {/* Avatar */}
        <View style={styles.avatarSection}>
          <Image source={{ uri: form.avatar }} style={styles.avatar} />
          <Text style={styles.nameText}>{form.name}</Text>
          <Text style={styles.joinDate}>Tham gia từ {form.joinDate}</Text>
        </View>

        {/* Profile Info */}
        <View style={styles.section}>
          <Text style={styles.sectionTitle}>Thông Tin Cá Nhân</Text>

          <View style={styles.field}>
            <Text style={styles.label}>Tên</Text>
            {isEditing ? (
              <TextInput
                style={styles.input}
                value={form.name}
                onChangeText={(text) => setForm({ ...form, name: text })}
                placeholder="Nhập tên của bạn"
              />
            ) : (
              <Text style={styles.value}>{form.name}</Text>
            )}
          </View>

          <View style={styles.field}>
            <Text style={styles.label}>Email</Text>
            {isEditing ? (
              <TextInput
                style={styles.input}
                value={form.email}
                onChangeText={(text) => setForm({ ...form, email: text })}
                placeholder="Nhập email"
                keyboardType="email-address"
              />
            ) : (
              <Text style={styles.value}>{form.email}</Text>
            )}
          </View>

          <View style={styles.field}>
            <Text style={styles.label}>Điện Thoại</Text>
            {isEditing ? (
              <TextInput
                style={styles.input}
                value={form.phone}
                onChangeText={(text) => setForm({ ...form, phone: text })}
                placeholder="Nhập số điện thoại"
                keyboardType="phone-pad"
              />
            ) : (
              <Text style={styles.value}>{form.phone}</Text>
            )}
          </View>

          <View style={styles.field}>
            <Text style={styles.label}>Địa Chỉ</Text>
            {isEditing ? (
              <TextInput
                style={[styles.input, styles.multilineInput]}
                value={form.address}
                onChangeText={(text) => setForm({ ...form, address: text })}
                placeholder="Nhập địa chỉ"
                multiline
                numberOfLines={3}
              />
            ) : (
              <Text style={styles.value}>{form.address}</Text>
            )}
          </View>
        </View>

        {/* Action Buttons */}
        <View style={styles.buttonGroup}>
          {isEditing ? (
            <>
              <AppButton title="Lưu" onPress={handleSubmit} style={styles.button} />
              <AppButton
                title="Hủy"
                onPress={() => {
                  setForm(mockUserProfile);
                  setIsEditing(false);
                }}
                variant="ghost"
                style={styles.button}
              />
            </>
          ) : (
            <AppButton title="Chỉnh Sửa" onPress={() => setIsEditing(true)} style={styles.button} />
          )}
        </View>
      </View>
    </ScrollView>
  );
};

const styles = StyleSheet.create({
  container: {
    flex: 1,
    backgroundColor: theme.colors.background,
  },
  content: {
    padding: theme.spacing.md,
  },
  avatarSection: {
    alignItems: 'center',
    marginBottom: theme.spacing.lg,
    paddingVertical: theme.spacing.lg,
  },
  avatar: {
    width: 100,
    height: 100,
    borderRadius: 50,
    marginBottom: theme.spacing.md,
    backgroundColor: theme.colors.border,
  },
  nameText: {
    fontSize: 22,
    fontWeight: '800',
    color: theme.colors.text,
  },
  joinDate: {
    fontSize: 12,
    color: theme.colors.muted,
    marginTop: theme.spacing.xs,
  },
  section: {
    marginBottom: theme.spacing.lg,
  },
  sectionTitle: {
    fontSize: 16,
    fontWeight: '700',
    color: theme.colors.text,
    marginBottom: theme.spacing.md,
  },
  field: {
    marginBottom: theme.spacing.md,
  },
  label: {
    fontSize: 12,
    color: theme.colors.muted,
    fontWeight: '600',
    marginBottom: theme.spacing.xs,
  },
  value: {
    fontSize: 14,
    color: theme.colors.text,
    paddingVertical: theme.spacing.sm,
    paddingHorizontal: theme.spacing.sm,
    backgroundColor: theme.colors.surface,
    borderRadius: 8,
    borderWidth: 1,
    borderColor: theme.colors.border,
  },
  input: {
    fontSize: 14,
    color: theme.colors.text,
    paddingVertical: theme.spacing.sm,
    paddingHorizontal: theme.spacing.sm,
    backgroundColor: theme.colors.surface,
    borderRadius: 8,
    borderWidth: 2,
    borderColor: theme.colors.primary,
  },
  multilineInput: {
    minHeight: 90,
    textAlignVertical: 'top',
  },
  buttonGroup: {
    gap: theme.spacing.sm,
    marginTop: theme.spacing.lg,
  },
  button: {
    width: '100%',
  },
});

export default ProfileScreen;