# this file is @generated
import typing as t

from ..serialization import StrEnum


class ModelType(StrEnum):
    """The type of model being served."""

    GENERATION = "generation"
    EMBEDDING = "embedding"
    OCR = "ocr"


ModelTypeLiteral: t.TypeAlias = t.Literal["generation", "embedding", "ocr"]
"""The values of :class:`ModelType`, which arguments take as plain strings too."""
