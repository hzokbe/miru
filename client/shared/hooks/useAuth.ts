import { useCallback, useEffect, useState } from "react";
import type { UserResponse } from "@/core/models/user/user-response";
import AuthService from "@/features/auth/services/auth-service";

const service = new AuthService();

export const useAuth = () => {
  const [isAuthenticated, setIsAuthenticated] = useState(false);

  const [isLoading, setIsLoading] = useState(true);

  const [user, setUser] = useState<UserResponse | null>();

  const checkIfIsAuthenticated = useCallback(async () => {
    try {
      setIsLoading(true);

      const user = await service.me();

      setIsAuthenticated(user != null);

      setUser(user);
    } catch {
      setIsAuthenticated(false);
    } finally {
      setIsLoading(false);
    }
  }, []);

  useEffect(() => {
    checkIfIsAuthenticated();
  }, [checkIfIsAuthenticated]);

  return {
    isAuthenticated,
    isLoading,
    user,
    checkIfIsAuthenticated,
  };
};
