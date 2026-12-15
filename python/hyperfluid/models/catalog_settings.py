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
    """The preset of a catalog, its AI model, its run limits, whether its Builder splits work across
    parallel agents, and the forge organization that holds its
    repositories.
    The catalog's harbor is the one whose forge and registry it uses (ADR-0060 D12): it is the
    route's, never a setting."""

    preset: Preset

    forge_org: str | None = None
    """The organization on the forge that holds its repositories."""

    model: AiModel | None = None

    parallel_workers: bool | None = None
    """Whether the Builder may split its work across parallel worker sub-agents. Absent until the
    catalog sets it, which is off: a model served one request at a time only queues them. Stored
    as NULL when unset and resolved ([`CatalogSettings::parallel_workers`]) when a run starts."""

    run_limits: RunLimits | None = None


class _CatalogSettingsParamRequired(t.TypedDict):
    preset: Preset | PresetLiteral


class CatalogSettingsParam(_CatalogSettingsParamRequired, total=False):
    """The JSON of :class:`CatalogSettings` as a dict, keyed by its JSON names: methods take either."""

    forge_org: str | None
    """The organization on the forge that holds its repositories."""

    model: AiModel | AiModelParam | None

    parallel_workers: bool | None
    """Whether the Builder may split its work across parallel worker sub-agents. Absent until the
    catalog sets it, which is off: a model served one request at a time only queues them. Stored
    as NULL when unset and resolved ([`CatalogSettings::parallel_workers`]) when a run starts."""

    run_limits: RunLimits | RunLimitsParam | None
