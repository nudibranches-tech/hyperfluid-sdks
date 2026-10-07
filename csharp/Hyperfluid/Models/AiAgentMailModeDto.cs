// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How the mailbox is provisioned (ADR-0027 / PRD-006). <c>External</c> is the
/// default: the create-agent payload predating this field (or one that omits
/// <c>mode</c>) keeps today's bring-your-own behaviour.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AiAgentMailModeDto>))]
public readonly partial record struct AiAgentMailModeDto(string Value) : IStringEnum<AiAgentMailModeDto>
{
    /// <summary><c>external</c></summary>
    public static AiAgentMailModeDto External { get; } = new("external");

    /// <summary><c>managed</c></summary>
    public static AiAgentMailModeDto Managed { get; } = new("managed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "external" or "managed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>external</c></summary>
        public const string External = "external";

        /// <summary><c>managed</c></summary>
        public const string Managed = "managed";
    }

    static AiAgentMailModeDto IStringEnum<AiAgentMailModeDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AiAgentMailModeDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
