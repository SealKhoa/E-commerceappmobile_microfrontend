import { z } from 'zod';

export const profileSchema = z.object({
  name: z.string().min(1, 'Tên không được rỗng'),
  email: z.string().email('Email không hợp lệ'),
});