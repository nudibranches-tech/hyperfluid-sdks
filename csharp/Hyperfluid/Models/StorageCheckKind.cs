// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One part of the organization's storage the tenant may see the state of.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<StorageCheckKind>))]
public readonly partial record struct StorageCheckKind(string Value) : IStringEnum<StorageCheckKind>
{
    /// <summary><c>organization</c></summary>
    public static StorageCheckKind Organization { get; } = new("organization");

    /// <summary><c>storage</c></summary>
    public static StorageCheckKind Storage { get; } = new("storage");

    /// <summary><c>access_policy</c></summary>
    public static StorageCheckKind AccessPolicy { get; } = new("access_policy");

    /// <summary><c>access_tokens</c></summary>
    public static StorageCheckKind AccessTokens { get; } = new("access_tokens");

    /// <summary><c>s3_gateway</c></summary>
    public static StorageCheckKind S3Gateway { get; } = new("s3_gateway");

    /// <summary><c>encryption</c></summary>
    public static StorageCheckKind Encryption { get; } = new("encryption");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "organization" or "storage" or "access_policy" or "access_tokens" or "s3_gateway" or "encryption";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>organization</c></summary>
        public const string Organization = "organization";

        /// <summary><c>storage</c></summary>
        public const string Storage = "storage";

        /// <summary><c>access_policy</c></summary>
        public const string AccessPolicy = "access_policy";

        /// <summary><c>access_tokens</c></summary>
        public const string AccessTokens = "access_tokens";

        /// <summary><c>s3_gateway</c></summary>
        public const string S3Gateway = "s3_gateway";

        /// <summary><c>encryption</c></summary>
        public const string Encryption = "encryption";
    }

    static StorageCheckKind IStringEnum<StorageCheckKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator StorageCheckKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
