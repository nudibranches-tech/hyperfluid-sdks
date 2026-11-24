// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TraceKind>))]
public readonly partial record struct TraceKind(string Value) : IStringEnum<TraceKind>
{
    /// <summary><c>entrypoint</c></summary>
    public static TraceKind Entrypoint { get; } = new("entrypoint");

    /// <summary><c>propagation</c></summary>
    public static TraceKind Propagation { get; } = new("propagation");

    /// <summary><c>sink</c></summary>
    public static TraceKind Sink { get; } = new("sink");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "entrypoint" or "propagation" or "sink";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>entrypoint</c></summary>
        public const string Entrypoint = "entrypoint";

        /// <summary><c>propagation</c></summary>
        public const string Propagation = "propagation";

        /// <summary><c>sink</c></summary>
        public const string Sink = "sink";
    }

    static TraceKind IStringEnum<TraceKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TraceKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
