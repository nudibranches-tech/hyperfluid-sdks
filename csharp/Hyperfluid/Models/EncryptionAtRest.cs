// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What Hyperfluid does about encryption at rest on a zone's new buckets. It
/// says what the platform adds, never what the disks do.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EncryptionAtRest>))]
public readonly partial record struct EncryptionAtRest(string Value) : IStringEnum<EncryptionAtRest>
{
    /// <summary><c>platform_sse_s3</c></summary>
    public static EncryptionAtRest PlatformSseS3 { get; } = new("platform_sse_s3");

    /// <summary><c>not_added_by_platform</c></summary>
    public static EncryptionAtRest NotAddedByPlatform { get; } = new("not_added_by_platform");

    /// <summary><c>provider_managed</c></summary>
    public static EncryptionAtRest ProviderManaged { get; } = new("provider_managed");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "platform_sse_s3" or "not_added_by_platform" or "provider_managed";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>platform_sse_s3</c></summary>
        public const string PlatformSseS3 = "platform_sse_s3";

        /// <summary><c>not_added_by_platform</c></summary>
        public const string NotAddedByPlatform = "not_added_by_platform";

        /// <summary><c>provider_managed</c></summary>
        public const string ProviderManaged = "provider_managed";
    }

    static EncryptionAtRest IStringEnum<EncryptionAtRest>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EncryptionAtRest(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
