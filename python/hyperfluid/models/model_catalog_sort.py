# this file is @generated
import typing as t

from ..serialization import StrEnum


class ModelCatalogSort(StrEnum):
    """Sortable columns of the organization's model catalog (`sort` on
    `GET .../sapience/model-catalog`). The cockpit's listing also sorts by the
    platform's decision; a tenant only ever sees models that are sold, so that
    column is not offered here."""

    MODEL = "model"
    CONTEXT_LENGTH = "context_length"
    PROMPT_PRICE = "prompt_price"
    COMPLETION_PRICE = "completion_price"


ModelCatalogSortLiteral: t.TypeAlias = t.Literal[
    "model", "context_length", "prompt_price", "completion_price"
]
"""The values of :class:`ModelCatalogSort`, which arguments take as plain strings too."""
