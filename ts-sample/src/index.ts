import { UserService } from './user.service';

const service = new UserService();
console.log(`Sandbox up. Users: ${service.findAll().length}`);