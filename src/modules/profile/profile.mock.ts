export interface UserProfile {
  id: string;
  name: string;
  email: string;
  phone: string;
  address: string;
  avatar: string;
  joinDate: string;
}

export const mockUserProfile: UserProfile = {
  id: '1',
  name: 'Nguyễn Văn A',
  email: 'nguyenvana@example.com',
  phone: '0987654321',
  address: '123 Đường Trần Hưng Đạo, TP.HCM',
  avatar: 'https://api.realworld.io/images/demo-avatar.jpg',
  joinDate: '2024-01-15',
};
