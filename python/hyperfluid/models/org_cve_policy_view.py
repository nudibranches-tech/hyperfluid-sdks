# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .cve_platform_policy import CvePlatformPolicy
    from .cve_rule import CveRule


@dataclasses.dataclass(kw_only=True)
class OrgCvePolicyView(BaseModel):
    """An organization's view: what applies to it, and its own rules."""

    organization_rules: list[CveRule]
    """The organization's own rules (it can only add to the platform's)."""

    platform: CvePlatformPolicy

    platform_rules: list[CveRule]
    """Preset + platform custom rules (read-only for the organization)."""
