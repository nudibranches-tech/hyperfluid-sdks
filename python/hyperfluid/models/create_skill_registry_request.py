# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .create_skill_request import CreateSkillRequest, CreateSkillRequestParam


@dataclasses.dataclass(kw_only=True)
class CreateSkillRegistryRequest(BaseModel):
    """Create a harbor registry, optionally with its first skills in the same call."""

    name: str
    """Slug: `[a-z0-9][a-z0-9-]*`, at most 63 characters, and never containing
    `--` (that pair separates registry from skill in the in-pod directory
    name, so it must not appear inside either half)."""

    auto_attach: bool | None = None
    """Pre-check this registry in the workstation create wizard."""

    description: str | None | Unset = UNSET

    display_name: str | None | Unset = UNSET

    root_doc: str | None | Unset = UNSET
    """`REGISTRY.md` content."""

    skills: t.Sequence[CreateSkillRequest | CreateSkillRequestParam] | None = None
    """Skills created together with the registry. A registry with only a root
    doc is valid, so this may be empty."""


class _CreateSkillRegistryRequestParamRequired(t.TypedDict):
    name: str
    """Slug: `[a-z0-9][a-z0-9-]*`, at most 63 characters, and never containing
    `--` (that pair separates registry from skill in the in-pod directory
    name, so it must not appear inside either half)."""


class CreateSkillRegistryRequestParam(
    _CreateSkillRegistryRequestParamRequired, total=False
):
    """The JSON of :class:`CreateSkillRegistryRequest` as a dict, keyed by its JSON names: methods take either."""

    auto_attach: bool
    """Pre-check this registry in the workstation create wizard."""

    description: str | None

    display_name: str | None

    root_doc: str | None
    """`REGISTRY.md` content."""

    skills: t.Sequence[CreateSkillRequest | CreateSkillRequestParam]
    """Skills created together with the registry. A registry with only a root
    doc is valid, so this may be empty."""
