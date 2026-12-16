# this file is @generated
import typing as t

from ..serialization import StrEnum


class StyleFont(StrEnum):
    """A font of the allow-list (Google Fonts, sans-serif UI faces). Absent means the system stack."""

    INTER = "Inter"
    SOURCE_SANS_3 = "Source Sans 3"
    ROBOTO = "Roboto"
    OPEN_SANS = "Open Sans"
    LATO = "Lato"
    NOTO_SANS = "Noto Sans"
    IBM_PLEX_SANS = "IBM Plex Sans"
    WORK_SANS = "Work Sans"
    NUNITO_SANS = "Nunito Sans"
    PUBLIC_SANS = "Public Sans"
    ATKINSON_HYPERLEGIBLE = "Atkinson Hyperlegible"
    FIRA_SANS = "Fira Sans"
    LEXEND = "Lexend"
    MONTSERRAT = "Montserrat"
    POPPINS = "Poppins"


StyleFontLiteral: t.TypeAlias = t.Literal[
    "Inter",
    "Source Sans 3",
    "Roboto",
    "Open Sans",
    "Lato",
    "Noto Sans",
    "IBM Plex Sans",
    "Work Sans",
    "Nunito Sans",
    "Public Sans",
    "Atkinson Hyperlegible",
    "Fira Sans",
    "Lexend",
    "Montserrat",
    "Poppins",
]
"""The values of :class:`StyleFont`, which arguments take as plain strings too."""
