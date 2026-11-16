// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// A channel's phase, as its gateway reports it.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<AiAgentChannelPhaseDto>))]
public readonly partial record struct AiAgentChannelPhaseDto(string Value) : IStringEnum<AiAgentChannelPhaseDto>
{
    /// <summary><c>Connecting</c></summary>
    public static AiAgentChannelPhaseDto Connecting { get; } = new("Connecting");

    /// <summary><c>Connected</c></summary>
    public static AiAgentChannelPhaseDto Connected { get; } = new("Connected");

    /// <summary><c>NeedsLogin</c></summary>
    public static AiAgentChannelPhaseDto NeedsLogin { get; } = new("NeedsLogin");

    /// <summary><c>Degraded</c></summary>
    public static AiAgentChannelPhaseDto Degraded { get; } = new("Degraded");

    /// <summary><c>Disabled</c></summary>
    public static AiAgentChannelPhaseDto Disabled { get; } = new("Disabled");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "Connecting" or "Connected" or "NeedsLogin" or "Degraded" or "Disabled";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>Connecting</c></summary>
        public const string Connecting = "Connecting";

        /// <summary><c>Connected</c></summary>
        public const string Connected = "Connected";

        /// <summary><c>NeedsLogin</c></summary>
        public const string NeedsLogin = "NeedsLogin";

        /// <summary><c>Degraded</c></summary>
        public const string Degraded = "Degraded";

        /// <summary><c>Disabled</c></summary>
        public const string Disabled = "Disabled";
    }

    static AiAgentChannelPhaseDto IStringEnum<AiAgentChannelPhaseDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator AiAgentChannelPhaseDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
