// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Managed-mode mailbox phase (PRD-006 FR7), mirroring the owned
/// <c>MailAccount</c>'s status.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AiAgentMailboxPhaseDto>))]
public readonly partial record struct AiAgentMailboxPhaseDto(string Value) : IStringEnum<AiAgentMailboxPhaseDto>
{
    /// <summary><c>provisioning</c></summary>
    public static AiAgentMailboxPhaseDto Provisioning { get; } = new("provisioning");

    /// <summary><c>ready</c></summary>
    public static AiAgentMailboxPhaseDto Ready { get; } = new("ready");

    /// <summary><c>error</c></summary>
    public static AiAgentMailboxPhaseDto Error { get; } = new("error");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "provisioning" or "ready" or "error";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>provisioning</c></summary>
        public const string Provisioning = "provisioning";

        /// <summary><c>ready</c></summary>
        public const string Ready = "ready";

        /// <summary><c>error</c></summary>
        public const string Error = "error";
    }

    static AiAgentMailboxPhaseDto IStringEnum<AiAgentMailboxPhaseDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AiAgentMailboxPhaseDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
