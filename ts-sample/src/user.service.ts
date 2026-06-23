import { User } from './user.model';

export class UserService {
  private readonly users: User[] = [
    { id: 1, name: 'Alice', email: 'alice@example.com' },
    { id: 2, name: 'Bob', email: 'bob@example.com' },
  ];

  findAll(): User[] {
    return [...this.users];
  }

  findById(id: number): User | undefined {
    return this.users.find(u => u.id === id);
  }

  create(user: User): User {
    if (!user) {
      throw new Error('user must not be null');
    }
    this.users.push(user);
    return user;
  }
}