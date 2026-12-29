# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .audio_channel_summary import AudioChannelSummary
    from .clipboard_channel_summary import ClipboardChannelSummary
    from .display_channel_summary import DisplayChannelSummary
    from .drive_channel_summary import DriveChannelSummary
    from .file_channel_summary import FileChannelSummary


@dataclasses.dataclass(kw_only=True)
class ChannelsSummary(BaseModel):
    """What a session may do with each channel, and why not:
    the viewer shows a control only for `allowed`, and says why otherwise."""

    audio: AudioChannelSummary

    clipboard: ClipboardChannelSummary

    display: DisplayChannelSummary

    drive: DriveChannelSummary

    file: FileChannelSummary
