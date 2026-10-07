# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .managed_postgresql_import_upload_multipart_variant import (
    ManagedPostgresqlImportUploadMultipartVariant,
)
from .managed_postgresql_import_upload_simple_variant import (
    ManagedPostgresqlImportUploadSimpleVariant,
)

ManagedPostgresqlImportUpload: t.TypeAlias = t.Annotated[
    ManagedPostgresqlImportUploadSimpleVariant
    | ManagedPostgresqlImportUploadMultipartVariant
    | UnknownVariant,
    Discriminator(
        "upload_type",
        {
            "simple": ManagedPostgresqlImportUploadSimpleVariant,
            "multipart": ManagedPostgresqlImportUploadMultipartVariant,
        },
    ),
]
"""How the browser uploads the file.

Told apart by `upload_type`; a variant this SDK version does not know is an `UnknownVariant`."""
