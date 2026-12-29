// this file is @generated
package cloud.hyperfluid.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import java.util.List;

class FlinkJobsTest {

    @Test
    void retrieveFlinkDeploymentJob() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"job_id\":\"sample\",\"name\":\"sample\",\"state\":\"sample\",\"tasks\":{\"canceled\":9007199254740993,\"failed\":9007199254740993,\"finished\":9007199254740993,\"running\":9007199254740993,\"total\":9007199254740993}}");
        mock.client
                .flinkJobs()
                .retrieveFlinkDeploymentJob(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of("GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/job"),
                mock.requests);
    }

    @Test
    void listFlinkDeploymentJobCheckpoints() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"counts\":{\"completed\":-9007199254740993,\"failed\":-9007199254740993,\"in_progress\":9007199254740993,\"restored\":9007199254740993,\"total\":-9007199254740993},\"history\":[{\"id\":-9007199254740993,\"is_savepoint\":true,\"status\":\"sample\"}]}");
        mock.client
                .flinkJobs()
                .listFlinkDeploymentJobCheckpoints(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/job/checkpoints"),
                mock.requests);
    }

    @Test
    void retrieveFlinkDeploymentJobGraph() throws Exception {
        PerseidMock mock =
                new PerseidMock(
                        200,
                        "application/json",
                        "{\"edges\":[{\"ship_strategy\":\"sample\",\"source\":\"sample\",\"target\":\"sample\"}],\"vertices\":[{\"id\":\"sample\",\"name\":\"sample\",\"parallelism\":9007199254740993,\"records_in\":9007199254740993,\"records_out\":9007199254740993,\"status\":\"sample\"}]}");
        mock.client
                .flinkJobs()
                .retrieveFlinkDeploymentJobGraph(
                        java.util.UUID.fromString("3fa85f64-5717-4562-b3fc-2c963f66afa6"));
        assertEquals(
                List.of(
                        "GET /api/v1/flink-deployments/3fa85f64-5717-4562-b3fc-2c963f66afa6/job/graph"),
                mock.requests);
    }
}
