// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<StreamConnectorStateDto>))]
public readonly partial record struct StreamConnectorStateDto(string Value) : IStringEnum<StreamConnectorStateDto>
{
    /// <summary><c>running</c></summary>
    public static StreamConnectorStateDto Running { get; } = new("running");

    /// <summary><c>paused</c></summary>
    public static StreamConnectorStateDto Paused { get; } = new("paused");

    /// <summary><c>stopped</c></summary>
    public static StreamConnectorStateDto Stopped { get; } = new("stopped");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "running" or "paused" or "stopped";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>running</c></summary>
        public const string Running = "running";

        /// <summary><c>paused</c></summary>
        public const string Paused = "paused";

        /// <summary><c>stopped</c></summary>
        public const string Stopped = "stopped";
    }

    static StreamConnectorStateDto IStringEnum<StreamConnectorStateDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator StreamConnectorStateDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
