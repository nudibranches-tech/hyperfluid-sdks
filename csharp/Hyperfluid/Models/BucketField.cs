// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Which fact about a bucket an environment variable receives.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<BucketField>))]
public readonly partial record struct BucketField(string Value) : IStringEnum<BucketField>
{
    /// <summary><c>endpoint</c></summary>
    public static BucketField Endpoint { get; } = new("endpoint");

    /// <summary><c>endpointHost</c></summary>
    public static BucketField EndpointHost { get; } = new("endpointHost");

    /// <summary><c>useTls</c></summary>
    public static BucketField UseTls { get; } = new("useTls");

    /// <summary><c>bucket</c></summary>
    public static BucketField Bucket { get; } = new("bucket");

    /// <summary><c>accessKeyId</c></summary>
    public static BucketField AccessKeyId { get; } = new("accessKeyId");

    /// <summary><c>secretAccessKey</c></summary>
    public static BucketField SecretAccessKey { get; } = new("secretAccessKey");

    /// <summary><c>region</c></summary>
    public static BucketField Region { get; } = new("region");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "endpoint" or "endpointHost" or "useTls" or "bucket" or "accessKeyId" or "secretAccessKey" or "region";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>endpoint</c></summary>
        public const string Endpoint = "endpoint";

        /// <summary><c>endpointHost</c></summary>
        public const string EndpointHost = "endpointHost";

        /// <summary><c>useTls</c></summary>
        public const string UseTls = "useTls";

        /// <summary><c>bucket</c></summary>
        public const string Bucket = "bucket";

        /// <summary><c>accessKeyId</c></summary>
        public const string AccessKeyId = "accessKeyId";

        /// <summary><c>secretAccessKey</c></summary>
        public const string SecretAccessKey = "secretAccessKey";

        /// <summary><c>region</c></summary>
        public const string Region = "region";
    }

    static BucketField IStringEnum<BucketField>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator BucketField(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
