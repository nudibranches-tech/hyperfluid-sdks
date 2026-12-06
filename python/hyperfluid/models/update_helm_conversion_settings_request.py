# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .helm_conversion_inference_key_kind import (
        HelmConversionInferenceKeyKind,
        HelmConversionInferenceKeyKindLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class UpdateHelmConversionSettingsRequest(BaseModel):
    """`PUT /settings`. A key and its kind go together: both or neither. A
    Hyperfluid model (`hyperfluidModel`) is the one kind that names no secret,
    and needs a `model`."""

    inference_key_kind: (
        HelmConversionInferenceKeyKind
        | HelmConversionInferenceKeyKindLiteral
        | None
        | Unset
    ) = UNSET

    inference_key_secret_id: UUID | None | Unset = UNSET
    """An organization-scoped plaintext secret holding the environment's key
    for the engine's provider. Absent for a Hyperfluid model."""

    model: str | None | Unset = UNSET
    """The model runs use; absent: the platform default for an OpenRouter
    key. For a Hyperfluid model, the gateway model's reference
    (`sapience:shared/<name>` or `sapience:flavor/<name>`), required."""


class UpdateHelmConversionSettingsRequestParam(t.TypedDict, total=False):
    """The JSON of :class:`UpdateHelmConversionSettingsRequest` as a dict, keyed by its JSON names: methods take either."""

    inference_key_kind: (
        HelmConversionInferenceKeyKind | HelmConversionInferenceKeyKindLiteral | None
    )

    inference_key_secret_id: UUID | None
    """An organization-scoped plaintext secret holding the environment's key
    for the engine's provider. Absent for a Hyperfluid model."""

    model: str | None
    """The model runs use; absent: the platform default for an OpenRouter
    key. For a Hyperfluid model, the gateway model's reference
    (`sapience:shared/<name>` or `sapience:flavor/<name>`), required."""
