// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Whether the bucket is under Object Lock.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BucketObjectLockStatus>))]
public readonly partial record struct BucketObjectLockStatus(string Value) : IStringEnum<BucketObjectLockStatus>
{
    /// <summary><c>enabled</c></summary>
    public static BucketObjectLockStatus Enabled { get; } = new("enabled");

    /// <summary><c>not_enabled</c></summary>
    public static BucketObjectLockStatus NotEnabled { get; } = new("not_enabled");

    /// <summary><c>unknown</c></summary>
    public static BucketObjectLockStatus Unknown { get; } = new("unknown");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "enabled" or "not_enabled" or "unknown";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>enabled</c></summary>
        public const string Enabled = "enabled";

        /// <summary><c>not_enabled</c></summary>
        public const string NotEnabled = "not_enabled";

        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";
    }

    static BucketObjectLockStatus IStringEnum<BucketObjectLockStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BucketObjectLockStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
