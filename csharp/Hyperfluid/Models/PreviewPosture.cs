// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What audit mode does to the workstation preview proxy.
/// </summary>
/// <remarks>
/// The preview forwards arbitrary HTTP and WebSocket traffic to any
/// non-reserved port a user listens on, so a <c>ttyd</c> on :8080 is a terminal the
/// console tap never sees. An audit mode that ignores that is theatre, so the
/// posture is an explicit, recorded decision rather than an oversight.
/// </remarks>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PreviewPosture>))]
public readonly partial record struct PreviewPosture(string Value) : IStringEnum<PreviewPosture>
{
    /// <summary><c>allow</c></summary>
    public static PreviewPosture Allow { get; } = new("allow");

    /// <summary><c>record</c></summary>
    public static PreviewPosture Record { get; } = new("record");

    /// <summary><c>block</c></summary>
    public static PreviewPosture Block { get; } = new("block");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "allow" or "record" or "block";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>allow</c></summary>
        public const string Allow = "allow";

        /// <summary><c>record</c></summary>
        public const string Record = "record";

        /// <summary><c>block</c></summary>
        public const string Block = "block";
    }

    static PreviewPosture IStringEnum<PreviewPosture>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PreviewPosture(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
