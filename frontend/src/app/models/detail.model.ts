export interface Detail {
  id: number;
  position: string;
  comment?: string;
  color?: string;
  // Store the Base64 string for the uploaded image
  referenceImage?: string;
  proof?: string;
}