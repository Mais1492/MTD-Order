/** A print detail as returned by the backend. File contents are downloaded separately. */
export interface Detail {
  id: number;
  position: string;
  comment?: string;
  color?: string;
  hasReferenceImage: boolean;
  referenceImageFilename?: string;
  hasProof: boolean;
  proofFilename?: string;
}

/** Print detail fields sent when creating an order (files travel as separate multipart parts). */
export interface DetailCreate {
  position: string;
  comment?: string | null;
  color?: string | null;
}

/** Files selected for one print detail, matched to the detail by its index. */
export interface DetailFiles {
  referenceImage?: File | null;
  proof?: File | null;
}

export type DetailFileType = 'reference-image' | 'proof';
