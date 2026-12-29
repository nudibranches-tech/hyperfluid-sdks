# this file is @generated
import typing as t

from ..serialization import StrEnum


class HelmConversionEngine(StrEnum):
    """Who converts. `openCode` is the opencode v2 runner with an OpenRouter key behind the key proxy.
    `local` is reserved: the console and the platform both refuse it (`engine_not_available`)."""

    OPEN_CODE = "openCode"
    LOCAL = "local"


HelmConversionEngineLiteral: t.TypeAlias = t.Literal["openCode", "local"]
"""The values of :class:`HelmConversionEngine`, which arguments take as plain strings too."""
