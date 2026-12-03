ALTER TABLE treinoexercicio
ADD COLUMN uuid UUID NOT NULL DEFAULT gen_random_uuid() UNIQUE;