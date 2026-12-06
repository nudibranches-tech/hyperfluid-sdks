# this file is @generated
import typing as t

from ..serialization import StrEnum


class HelmConversionEngine(StrEnum):
    """Who converts (plan README, V6). `openCode` is the opencode v2 runner with
    an OpenRouter key behind the key proxy. `local` is reserved: the console
    and the operator both refuse it (`engine_not_available`).

    `claudeCode` (the Claude Code CLI) is retired with the `ws-base/default`
    image (ADR-0074, #6032). It is read and never written: a request naming it
    is refused, and a CR an earlier release created still parses, so the
    controller keeps watching it and fails it at its next reconcile. It is in
    no schema, the CRD's and the API's alike."""

    OPEN_CODE = "openCode"
    LOCAL = "local"


HelmConversionEngineLiteral: t.TypeAlias = t.Literal["openCode", "local"]
"""The values of :class:`HelmConversionEngine`, which arguments take as plain strings too."""
