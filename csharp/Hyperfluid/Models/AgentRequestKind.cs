// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which workstation surface a recorded agent request came through.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AgentRequestKind>))]
public readonly partial record struct AgentRequestKind(string Value) : IStringEnum<AgentRequestKind>
{
    /// <summary><c>prompt</c></summary>
    public static AgentRequestKind Prompt { get; } = new("prompt");

    /// <summary><c>permission_reply</c></summary>
    public static AgentRequestKind PermissionReply { get; } = new("permission_reply");

    /// <summary><c>question_reply</c></summary>
    public static AgentRequestKind QuestionReply { get; } = new("question_reply");

    /// <summary><c>permission_policy_change</c></summary>
    public static AgentRequestKind PermissionPolicyChange { get; } = new("permission_policy_change");

    /// <summary><c>inline_edit_instruction</c></summary>
    public static AgentRequestKind InlineEditInstruction { get; } = new("inline_edit_instruction");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "prompt"
                or "permission_reply"
                or "question_reply"
                or "permission_policy_change"
                or "inline_edit_instruction";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>prompt</c></summary>
        public const string Prompt = "prompt";

        /// <summary><c>permission_reply</c></summary>
        public const string PermissionReply = "permission_reply";

        /// <summary><c>question_reply</c></summary>
        public const string QuestionReply = "question_reply";

        /// <summary><c>permission_policy_change</c></summary>
        public const string PermissionPolicyChange = "permission_policy_change";

        /// <summary><c>inline_edit_instruction</c></summary>
        public const string InlineEditInstruction = "inline_edit_instruction";
    }

    static AgentRequestKind IStringEnum<AgentRequestKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AgentRequestKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
