// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Bifrost event outcome (ADR-0022 event contract <c>status</c> field).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BifrostEventStatus>))]
public readonly partial record struct BifrostEventStatus(string Value) : IStringEnum<BifrostEventStatus>
{
    /// <summary><c>ok</c></summary>
    public static BifrostEventStatus Ok { get; } = new("ok");

    /// <summary><c>error</c></summary>
    public static BifrostEventStatus Error { get; } = new("error");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "ok" or "error";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>ok</c></summary>
        public const string Ok = "ok";

        /// <summary><c>error</c></summary>
        public const string Error = "error";
    }

    static BifrostEventStatus IStringEnum<BifrostEventStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BifrostEventStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
