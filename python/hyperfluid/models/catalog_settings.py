# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .ai_model import AiModel, AiModelParam
    from .preset import Preset, PresetLiteral
    from .run_limits import RunLimits, RunLimitsParam


@dataclasses.dataclass(kw_only=True)
class CatalogSettings(BaseModel):
    """The preset of a catalog, its AI model, its run limits and the forge organization that holds its
    repositories.
    The catalog's harbor is the one whose forge and registry it uses (ADR-0060 D12): it is the
    route's, never a setting."""

    preset: Preset

    forge_org: str | None = None
    """The organization on the forge that holds its repositories."""

    model: AiModel | None = None

    run_limits: RunLimits | None = None


class _CatalogSettingsParamRequired(t.TypedDict):
    preset: Preset | PresetLiteral


class CatalogSettingsParam(_CatalogSettingsParamRequired, total=False):
    """The JSON of :class:`CatalogSettings` as a dict, keyed by its JSON names: methods take either."""

    forge_org: str | None
    """The organization on the forge that holds its repositories."""

    model: AiModel | AiModelParam | None

    run_limits: RunLimits | RunLimitsParam | None
