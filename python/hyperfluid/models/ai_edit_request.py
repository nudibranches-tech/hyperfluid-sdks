# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class AiEditRequest(BaseModel):
    """The `AiEditRequest` object."""

    instruction: str
    """Natural-language instruction, e.g. "add error handling", "make it async"."""

    selection: str
    """The code the user selected to rewrite."""

    context: str | None | Unset = UNSET
    """Optional surrounding code (rest of the file / function) for context. Sent
    for reference only — the model must not echo it back."""

    language: str | None | Unset = UNSET
    """Language id for the prompt (e.g. "typescript", "rust"). Best-effort hint."""

    model: str | None | Unset = UNSET
    """Override the model id for this edit (paired with `provider`). Falls back to
    the workstation's configured model when unset."""

    provider: str | None | Unset = UNSET
    """Override the inference PROVIDER for THIS edit ("sapience" | "openrouter"),
    so the IDE can pick the inline-edit model independently of the agent (the
    per-VM inline selector). Falls back to the workstation's configured
    provider when unset. The key is still resolved server-side from the
    workstation's own secrets, so the override can't exfiltrate anything."""


class _AiEditRequestParamRequired(t.TypedDict):
    instruction: str
    """Natural-language instruction, e.g. "add error handling", "make it async"."""

    selection: str
    """The code the user selected to rewrite."""


class AiEditRequestParam(_AiEditRequestParamRequired, total=False):
    """The JSON of :class:`AiEditRequest` as a dict, keyed by its JSON names: methods take either."""

    context: str | None
    """Optional surrounding code (rest of the file / function) for context. Sent
    for reference only — the model must not echo it back."""

    language: str | None
    """Language id for the prompt (e.g. "typescript", "rust"). Best-effort hint."""

    model: str | None
    """Override the model id for this edit (paired with `provider`). Falls back to
    the workstation's configured model when unset."""

    provider: str | None
    """Override the inference PROVIDER for THIS edit ("sapience" | "openrouter"),
    so the IDE can pick the inline-edit model independently of the agent (the
    per-VM inline selector). Falls back to the workstation's configured
    provider when unset. The key is still resolved server-side from the
    workstation's own secrets, so the override can't exfiltrate anything."""
