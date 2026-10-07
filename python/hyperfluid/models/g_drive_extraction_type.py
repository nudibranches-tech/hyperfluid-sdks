# this file is @generated
import typing as t

from ..serialization import StrEnum


class GDriveExtractionType(StrEnum):
    """Extraction step type for the GDrive connector"""

    OMNIFEED = "omnifeed"
    PDFEED = "pdfeed"


GDriveExtractionTypeLiteral: t.TypeAlias = t.Literal["omnifeed", "pdfeed"]
"""The values of :class:`GDriveExtractionType`, which arguments take as plain strings too."""
