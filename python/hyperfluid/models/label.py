# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import FROM_CONTENT, TaggedUnionModel, UnknownVariant

if t.TYPE_CHECKING:
    from .label_type_dynamic_variant import LabelTypeDynamicVariant
    from .label_type_static_variant import LabelTypeStaticVariant


@dataclasses.dataclass(kw_only=True)
class Label(TaggedUnionModel):
    """Full label definition supporting both static and dynamic types.
    This is the primary type used for document classification labels.

    Example YAML:
    ```yaml
    # Static label
    - id: facture_eau
      type: static
      description: "Water utility invoices"

    # Dynamic label with placeholders
    - id: travaux
      type: dynamic
      description: "Construction work documents"
      format: "TRAVAUX/{year}/{date}-{work_name}"
      placeholders:
        - id: year
          source: "Extract the year from the document"
          format: "YYYY"
          rules: ["Must be 4 digits"]
    ```"""

    _DISCRIMINATOR: t.ClassVar[str] = "type"
    _DISCRIMINATOR_ATTR: t.ClassVar[str] = "type"
    _CONTENT_ATTR: t.ClassVar[str] = "content"
    _VARIANTS: t.ClassVar[t.Mapping[str, str | None]] = {
        "static": "LabelTypeStaticVariant",
        "dynamic": "LabelTypeDynamicVariant",
    }

    type: t.Literal[
        "static",
        "dynamic",
    ] = FROM_CONTENT
    """Defaults to the tag of the `content` model."""
    content: LabelTypeStaticVariant | LabelTypeDynamicVariant | UnknownVariant
    """The variant; an `UnknownVariant` when this SDK version does not know it."""

    description: str
    """Human-readable description for LLM classification"""

    id: str
    """Unique identifier for this label"""
