// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The owner's desktop session unit in the guest.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BluewarpSessionState>))]
public readonly partial record struct BluewarpSessionState(string Value) : IStringEnum<BluewarpSessionState>
{
    /// <summary><c>running</c></summary>
    public static BluewarpSessionState Running { get; } = new("running");

    /// <summary><c>starting</c></summary>
    public static BluewarpSessionState Starting { get; } = new("starting");

    /// <summary><c>failed</c></summary>
    public static BluewarpSessionState Failed { get; } = new("failed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "running" or "starting" or "failed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>running</c></summary>
        public const string Running = "running";

        /// <summary><c>starting</c></summary>
        public const string Starting = "starting";

        /// <summary><c>failed</c></summary>
        public const string Failed = "failed";
    }

    static BluewarpSessionState IStringEnum<BluewarpSessionState>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BluewarpSessionState(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
