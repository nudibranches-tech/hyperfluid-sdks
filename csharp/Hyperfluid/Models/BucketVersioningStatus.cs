// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What the backend holds for the bucket.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BucketVersioningStatus>))]
public readonly partial record struct BucketVersioningStatus(string Value) : IStringEnum<BucketVersioningStatus>
{
    /// <summary><c>unversioned</c></summary>
    public static BucketVersioningStatus Unversioned { get; } = new("unversioned");

    /// <summary><c>enabled</c></summary>
    public static BucketVersioningStatus Enabled { get; } = new("enabled");

    /// <summary><c>suspended</c></summary>
    public static BucketVersioningStatus Suspended { get; } = new("suspended");

    /// <summary><c>unknown</c></summary>
    public static BucketVersioningStatus Unknown { get; } = new("unknown");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "unversioned" or "enabled" or "suspended" or "unknown";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>unversioned</c></summary>
        public const string Unversioned = "unversioned";

        /// <summary><c>enabled</c></summary>
        public const string Enabled = "enabled";

        /// <summary><c>suspended</c></summary>
        public const string Suspended = "suspended";

        /// <summary><c>unknown</c></summary>
        public const string Unknown = "unknown";
    }

    static BucketVersioningStatus IStringEnum<BucketVersioningStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BucketVersioningStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
