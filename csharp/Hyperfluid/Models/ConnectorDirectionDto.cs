// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ConnectorDirectionDto>))]
public readonly partial record struct ConnectorDirectionDto(string Value) : IStringEnum<ConnectorDirectionDto>
{
    /// <summary><c>source</c></summary>
    public static ConnectorDirectionDto Source { get; } = new("source");

    /// <summary><c>sink</c></summary>
    public static ConnectorDirectionDto Sink { get; } = new("sink");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "source" or "sink";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>source</c></summary>
        public const string Source = "source";

        /// <summary><c>sink</c></summary>
        public const string Sink = "sink";
    }

    static ConnectorDirectionDto IStringEnum<ConnectorDirectionDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ConnectorDirectionDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
