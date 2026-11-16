// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AiAgentWidgetPhaseDto>))]
public readonly partial record struct AiAgentWidgetPhaseDto(string Value) : IStringEnum<AiAgentWidgetPhaseDto>
{
    /// <summary><c>NotConfigured</c></summary>
    public static AiAgentWidgetPhaseDto NotConfigured { get; } = new("NotConfigured");

    /// <summary><c>Active</c></summary>
    public static AiAgentWidgetPhaseDto Active { get; } = new("Active");

    /// <summary><c>Disabled</c></summary>
    public static AiAgentWidgetPhaseDto Disabled { get; } = new("Disabled");

    /// <summary><c>AgentStopped</c></summary>
    public static AiAgentWidgetPhaseDto AgentStopped { get; } = new("AgentStopped");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "NotConfigured" or "Active" or "Disabled" or "AgentStopped";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>NotConfigured</c></summary>
        public const string NotConfigured = "NotConfigured";

        /// <summary><c>Active</c></summary>
        public const string Active = "Active";

        /// <summary><c>Disabled</c></summary>
        public const string Disabled = "Disabled";

        /// <summary><c>AgentStopped</c></summary>
        public const string AgentStopped = "AgentStopped";
    }

    static AiAgentWidgetPhaseDto IStringEnum<AiAgentWidgetPhaseDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AiAgentWidgetPhaseDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
