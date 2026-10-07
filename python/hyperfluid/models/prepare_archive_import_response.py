# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .prepare_archive_import_response_multipart_variant import (
    PrepareArchiveImportResponseMultipartVariant,
)
from .prepare_archive_import_response_simple_variant import (
    PrepareArchiveImportResponseSimpleVariant,
)

PrepareArchiveImportResponse: t.TypeAlias = t.Annotated[
    PrepareArchiveImportResponseSimpleVariant
    | PrepareArchiveImportResponseMultipartVariant
    | UnknownVariant,
    Discriminator(
        "upload_type",
        {
            "simple": PrepareArchiveImportResponseSimpleVariant,
            "multipart": PrepareArchiveImportResponseMultipartVariant,
        },
    ),
]
"""Told apart by `upload_type`; a variant this SDK version does not know is an `UnknownVariant`."""
