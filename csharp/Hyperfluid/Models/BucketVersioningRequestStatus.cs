// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a versioning write asks for. <c>unset</c> is the escape door of a
/// versioning the backend never held (a create-time setting the zone
/// refused): it removes the setting, and is refused once the backend holds
/// versioning or the bucket is under Object Lock.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BucketVersioningRequestStatus>))]
public readonly partial record struct BucketVersioningRequestStatus(string Value)
    : IStringEnum<BucketVersioningRequestStatus>
{
    /// <summary><c>enabled</c></summary>
    public static BucketVersioningRequestStatus Enabled { get; } = new("enabled");

    /// <summary><c>suspended</c></summary>
    public static BucketVersioningRequestStatus Suspended { get; } = new("suspended");

    /// <summary><c>unset</c></summary>
    public static BucketVersioningRequestStatus Unset { get; } = new("unset");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "enabled" or "suspended" or "unset";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>enabled</c></summary>
        public const string Enabled = "enabled";

        /// <summary><c>suspended</c></summary>
        public const string Suspended = "suspended";

        /// <summary><c>unset</c></summary>
        public const string Unset = "unset";
    }

    static BucketVersioningRequestStatus IStringEnum<BucketVersioningRequestStatus>.FromValue(string value) =>
        new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BucketVersioningRequestStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
