// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// When a disk change reaches the guest (ADR-0079 D5).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<DiskApplyMode>))]
public readonly partial record struct DiskApplyMode(string Value) : IStringEnum<DiskApplyMode>
{
    /// <summary><c>restart</c></summary>
    public static DiskApplyMode Restart { get; } = new("restart");

    /// <summary><c>now</c></summary>
    public static DiskApplyMode Now { get; } = new("now");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "restart" or "now";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>restart</c></summary>
        public const string Restart = "restart";

        /// <summary><c>now</c></summary>
        public const string Now = "now";
    }

    static DiskApplyMode IStringEnum<DiskApplyMode>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator DiskApplyMode(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
