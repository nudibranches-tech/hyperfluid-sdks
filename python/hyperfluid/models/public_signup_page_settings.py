# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .public_signup_size_option import PublicSignupSizeOption
    from .signup_field_mode import SignupFieldMode
    from .signup_intended_use_option import SignupIntendedUseOption
    from .signup_requester_kind_option import SignupRequesterKindOption


@dataclasses.dataclass(kw_only=True)
class PublicSignupPageSettings(BaseModel):
    """The public read the landing, signup and invitation pages make on load."""

    background_intensity: int
    """Strength of the glow behind the public pages, in percent: 0 draws no
    glow, 100 the strongest."""

    intended_use_mode: SignupFieldMode

    intended_use_options: list[SignupIntendedUseOption]
    """The choices of "How do you plan to use the trial?", in display order.
    1 to 5."""

    partner_logo_urls: list[str]
    """External https images shown after the Hyperfluid logo, in display
    order. At most 4, possibly none."""

    requester_kind_mode: SignupFieldMode

    requester_kind_options: list[SignupRequesterKindOption]
    """The choices of "You are signing up as", in display order. 1 to 5."""

    size_options: list[PublicSignupSizeOption]
    """The sizes to pick from, in display order. Never empty."""

    use_case_mode: SignupFieldMode

    background_tint: str | None = None
    """`#rrggbb` colour of the soft glow behind the public pages, or null for
    the theme colour."""
