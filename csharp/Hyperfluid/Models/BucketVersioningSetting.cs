// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a bucket's versioning may be set to. It cannot go back to
/// <c>unversioned</c>: an S3 bucket's versioning is suspended, never removed.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BucketVersioningSetting>))]
public readonly partial record struct BucketVersioningSetting(string Value) : IStringEnum<BucketVersioningSetting>
{
    /// <summary><c>enabled</c></summary>
    public static BucketVersioningSetting Enabled { get; } = new("enabled");

    /// <summary><c>suspended</c></summary>
    public static BucketVersioningSetting Suspended { get; } = new("suspended");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "enabled" or "suspended";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>enabled</c></summary>
        public const string Enabled = "enabled";

        /// <summary><c>suspended</c></summary>
        public const string Suspended = "suspended";
    }

    static BucketVersioningSetting IStringEnum<BucketVersioningSetting>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BucketVersioningSetting(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
