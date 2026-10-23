// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<QuotaResourceType>))]
public readonly partial record struct QuotaResourceType(string Value) : IStringEnum<QuotaResourceType>
{
    /// <summary><c>harbor</c></summary>
    public static QuotaResourceType Harbor { get; } = new("harbor");

    /// <summary><c>data_dock</c></summary>
    public static QuotaResourceType DataDock { get; } = new("data_dock");

    /// <summary><c>pipeline</c></summary>
    public static QuotaResourceType Pipeline { get; } = new("pipeline");

    /// <summary><c>model_serving</c></summary>
    public static QuotaResourceType ModelServing { get; } = new("model_serving");

    /// <summary><c>user</c></summary>
    public static QuotaResourceType User { get; } = new("user");

    /// <summary><c>api_key</c></summary>
    public static QuotaResourceType ApiKey { get; } = new("api_key");

    /// <summary><c>service_account</c></summary>
    public static QuotaResourceType ServiceAccount { get; } = new("service_account");

    /// <summary><c>kafka_service</c></summary>
    public static QuotaResourceType KafkaService { get; } = new("kafka_service");

    /// <summary><c>nextflow_environment</c></summary>
    public static QuotaResourceType NextflowEnvironment { get; } = new("nextflow_environment");

    /// <summary><c>virtual_machine</c></summary>
    public static QuotaResourceType VirtualMachine { get; } = new("virtual_machine");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "harbor"
                or "data_dock"
                or "pipeline"
                or "model_serving"
                or "user"
                or "api_key"
                or "service_account"
                or "kafka_service"
                or "nextflow_environment"
                or "virtual_machine";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>harbor</c></summary>
        public const string Harbor = "harbor";

        /// <summary><c>data_dock</c></summary>
        public const string DataDock = "data_dock";

        /// <summary><c>pipeline</c></summary>
        public const string Pipeline = "pipeline";

        /// <summary><c>model_serving</c></summary>
        public const string ModelServing = "model_serving";

        /// <summary><c>user</c></summary>
        public const string User = "user";

        /// <summary><c>api_key</c></summary>
        public const string ApiKey = "api_key";

        /// <summary><c>service_account</c></summary>
        public const string ServiceAccount = "service_account";

        /// <summary><c>kafka_service</c></summary>
        public const string KafkaService = "kafka_service";

        /// <summary><c>nextflow_environment</c></summary>
        public const string NextflowEnvironment = "nextflow_environment";

        /// <summary><c>virtual_machine</c></summary>
        public const string VirtualMachine = "virtual_machine";
    }

    static QuotaResourceType IStringEnum<QuotaResourceType>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator QuotaResourceType(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
