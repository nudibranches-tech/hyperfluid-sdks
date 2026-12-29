# this file is @generated
from __future__ import annotations

import typing as t

from ..serialization import Discriminator, UnknownVariant
from .message_part_command_report_variant import MessagePartCommandReportVariant
from .message_part_file_variant import MessagePartFileVariant
from .message_part_patch_variant import MessagePartPatchVariant
from .message_part_reasoning_variant import MessagePartReasoningVariant
from .message_part_subagent_report_variant import MessagePartSubagentReportVariant
from .message_part_text_variant import MessagePartTextVariant
from .message_part_tool_variant import MessagePartToolVariant

MessagePart: t.TypeAlias = t.Annotated[
    MessagePartTextVariant
    | MessagePartReasoningVariant
    | MessagePartToolVariant
    | MessagePartSubagentReportVariant
    | MessagePartCommandReportVariant
    | MessagePartPatchVariant
    | MessagePartFileVariant
    | UnknownVariant,
    Discriminator(
        "kind",
        {
            "text": MessagePartTextVariant,
            "reasoning": MessagePartReasoningVariant,
            "tool": MessagePartToolVariant,
            "subagent_report": MessagePartSubagentReportVariant,
            "command_report": MessagePartCommandReportVariant,
            "patch": MessagePartPatchVariant,
            "file": MessagePartFileVariant,
        },
    ),
]
"""One renderable piece of an agent turn. opencode emits a rich part stream
(prose, reasoning, tool calls, filesystem patches); we surface the agentic
ones so the UI can show what the agent DID — files read/edited, commands
run, diffs applied — not just its final prose. `kind` is the discriminator.

Told apart by `kind`; a variant this SDK version does not know is an `UnknownVariant`."""
