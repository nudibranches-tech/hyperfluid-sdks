# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .capture_summary import CaptureSummary
    from .design_check import DesignCheck
    from .design_feature import DesignFeature
    from .design_role import DesignRole
    from .design_screen import DesignScreen
    from .design_source import DesignSource
    from .design_source_option import DesignSourceOption
    from .design_system_fact import DesignSystemFact
    from .template_fact import TemplateFact
    from .translation_missing import TranslationMissing


@dataclasses.dataclass(kw_only=True)
class DesignView(BaseModel):
    """The Design tab (`GET …/products/{id}/design`)."""

    checks: list[DesignCheck]

    features: list[DesignFeature]

    issues: list[str]
    """What went wrong reading the Spec or `yggdrasil.yaml` at that commit."""

    languages: list[str]

    roles: list[DesignRole]

    screens: list[DesignScreen]

    source: DesignSource

    sources: list[DesignSourceOption]
    """The version bar: the releases, newest first, then the head of `main`."""

    translations: list[TranslationMissing]

    capture: CaptureSummary | None = None

    design_system: DesignSystemFact | None = None

    discovered_pages: int | None = None
    """Pages the last crawl of the app found (Describe what's built); `None`: never crawled."""

    template: TemplateFact | None = None
