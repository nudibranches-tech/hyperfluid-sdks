// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<TestImagePullFailureReason>))]
public readonly partial record struct TestImagePullFailureReason(string Value) : IStringEnum<TestImagePullFailureReason>
{
    /// <summary><c>AUTH</c></summary>
    public static TestImagePullFailureReason Auth { get; } = new("AUTH");

    /// <summary><c>NOT_FOUND</c></summary>
    public static TestImagePullFailureReason NotFound { get; } = new("NOT_FOUND");

    /// <summary><c>TAG_NOT_FOUND</c></summary>
    public static TestImagePullFailureReason TagNotFound { get; } = new("TAG_NOT_FOUND");

    /// <summary><c>NETWORK</c></summary>
    public static TestImagePullFailureReason Network { get; } = new("NETWORK");

    /// <summary><c>PROTOCOL</c></summary>
    public static TestImagePullFailureReason Protocol { get; } = new("PROTOCOL");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "AUTH" or "NOT_FOUND" or "TAG_NOT_FOUND" or "NETWORK" or "PROTOCOL";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>AUTH</c></summary>
        public const string Auth = "AUTH";

        /// <summary><c>NOT_FOUND</c></summary>
        public const string NotFound = "NOT_FOUND";

        /// <summary><c>TAG_NOT_FOUND</c></summary>
        public const string TagNotFound = "TAG_NOT_FOUND";

        /// <summary><c>NETWORK</c></summary>
        public const string Network = "NETWORK";

        /// <summary><c>PROTOCOL</c></summary>
        public const string Protocol = "PROTOCOL";
    }

    static TestImagePullFailureReason IStringEnum<TestImagePullFailureReason>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator TestImagePullFailureReason(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
