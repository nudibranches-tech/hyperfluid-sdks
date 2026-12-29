# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .inference_rule_view import InferenceRuleView
    from .tag_certification_requirement import TagCertificationRequirement


@dataclasses.dataclass(kw_only=True)
class InferenceRulesView(BaseModel):
    """The organization's inference routing rules, with what a new value must respect."""

    available: bool
    """Whether federation is enabled on this installation. Off, the rules govern nothing and
    cannot be set."""

    known_certifications: list[str]
    """The certifications an organization may require: those the platform asserts on a site or
    names in a routing policy."""

    platform_certifications: list[str]
    """Certifications the platform requires of every organization (the rule's platform default):
    the organization's list keeps them."""

    rules: list[InferenceRuleView]
    """The four rules, in dependency order."""

    tag_requirements: list[TagCertificationRequirement]
    """The platform tag vocabulary: which certifications each tag demands."""
